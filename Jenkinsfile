// ════════════════════════════════════════════════════════════════
// Jenkinsfile — Selenium AWS SDET Project
// Pipeline: GitHub → Maven → Docker → Selenium → S3 → CloudWatch
// ════════════════════════════════════════════════════════════════

pipeline {

    agent any

    // ── Environment Variables ──
    environment {
        PROJECT_NAME  = 'selenium-aws-project'
        DOCKER_IMAGE  = 'selenium-aws-tests'
        S3_BUCKET     = 'selenium-reports-YOUR-NAME'    // ← CHANGE THIS to your bucket name
        AWS_REGION    = 'us-east-1'                     // ← CHANGE to your region
        REPORT_FILE   = 'test-output/ExtentReport.html'
    }

    stages {

        // ════════════════════════════════════════
        // STAGE 1: Pull code from GitHub
        // ════════════════════════════════════════
        stage('1 - Checkout Code') {
            steps {
                echo '==============================='
                echo ' STAGE 1: CHECKOUT FROM GITHUB '
                echo '==============================='

                // Cleans workspace and pulls latest code
                checkout scm

                echo "✅ Code checked out from GitHub"
                sh 'ls -la'  // show files pulled
            }
        }

        // ════════════════════════════════════════
        // STAGE 2: Maven compile (no tests yet)
        // ════════════════════════════════════════
        stage('2 - Maven Build') {
            steps {
                echo '==============================='
                echo ' STAGE 2: MAVEN BUILD           '
                echo '==============================='

                sh 'mvn clean compile -q'

                echo "✅ Maven build successful"
            }
        }

        // ════════════════════════════════════════
        // STAGE 3: Build Docker Image
        // ════════════════════════════════════════
        stage('3 - Docker Build') {
            steps {
                echo '==============================='
                echo ' STAGE 3: DOCKER IMAGE BUILD    '
                echo '==============================='

                // Build image from Dockerfile
                sh "docker build -t ${DOCKER_IMAGE}:${BUILD_NUMBER} ."
                sh "docker tag ${DOCKER_IMAGE}:${BUILD_NUMBER} ${DOCKER_IMAGE}:latest"

                echo "✅ Docker image built: ${DOCKER_IMAGE}:${BUILD_NUMBER}"
            }
        }

        // ════════════════════════════════════════
        // STAGE 4: Run Selenium Tests in Docker
        // ════════════════════════════════════════
        stage('4 - Run Selenium Tests') {
            steps {
                echo '==============================='
                echo ' STAGE 4: RUNNING SELENIUM TESTS'
                echo '==============================='

                sh '''
                    # Create output directory on host
                    mkdir -p test-output screenshots

                    # Run tests inside Docker container
                    docker run \
                        --name selenium-run-${BUILD_NUMBER} \
                        --shm-size=2g \
                        ${DOCKER_IMAGE}:${BUILD_NUMBER}

                    echo "Tests finished. Copying reports out of container..."

                    # Copy test results from container to Jenkins workspace
                    docker cp selenium-run-${BUILD_NUMBER}:/app/test-output ./test-output
                    docker cp selenium-run-${BUILD_NUMBER}:/app/screenshots ./screenshots 2>/dev/null || true

                    # Remove container (cleanup)
                    docker rm selenium-run-${BUILD_NUMBER}

                    # List output
                    echo "=== Files in test-output/ ==="
                    ls -la test-output/ || echo "No output folder found"
                '''

                echo "✅ Selenium tests completed"
            }
        }

        // ════════════════════════════════════════
        // STAGE 5: Publish HTML Report in Jenkins
        // ════════════════════════════════════════
        stage('5 - Publish HTML Report') {
            steps {
                echo '==============================='
                echo ' STAGE 5: PUBLISHING HTML REPORT'
                echo '==============================='
            }
            post {
                always {
                    // Jenkins HTML Publisher Plugin — shows report in Jenkins UI
                    publishHTML(target: [
                        allowMissing         : false,
                        alwaysLinkToLastBuild: true,
                        keepAll              : true,
                        reportDir            : 'test-output',
                        reportFiles          : 'ExtentReport.html',
                        reportName           : 'Selenium Extent Report'
                    ])
                    echo "✅ HTML Report published in Jenkins"
                }
            }
        }

        // ════════════════════════════════════════
        // STAGE 6: Upload Reports to AWS S3
        // ════════════════════════════════════════
        stage('6 - Upload to S3') {
            steps {
                echo '==============================='
                echo ' STAGE 6: UPLOADING TO AWS S3   '
                echo '==============================='

                sh '''
                    # Upload HTML report
                    aws s3 cp test-output/ExtentReport.html \
                        s3://${S3_BUCKET}/build-${BUILD_NUMBER}/ExtentReport.html \
                        --region ${AWS_REGION}

                    # Upload screenshots folder (if exists)
                    if [ -d "screenshots" ] && [ "$(ls -A screenshots)" ]; then
                        aws s3 cp screenshots/ \
                            s3://${S3_BUCKET}/build-${BUILD_NUMBER}/screenshots/ \
                            --recursive \
                            --region ${AWS_REGION}
                    fi

                    # Upload Jenkins console log link
                    echo "Build ${BUILD_NUMBER} - ${BUILD_URL}" > build-info.txt
                    aws s3 cp build-info.txt \
                        s3://${S3_BUCKET}/build-${BUILD_NUMBER}/build-info.txt \
                        --region ${AWS_REGION}

                    echo "========================================="
                    echo "✅ Reports uploaded to S3!"
                    echo "Report URL:"
                    echo "https://${S3_BUCKET}.s3.${AWS_REGION}.amazonaws.com/build-${BUILD_NUMBER}/ExtentReport.html"
                    echo "========================================="
                '''
            }
        }
    }

    // ════════════════════════════════════════
    // POST: Cleanup and notifications
    // ════════════════════════════════════════
    post {

        always {
            echo "==============================="
            echo " POST: CLEANUP                 "
            echo "==============================="

            // Remove Docker image to free disk space
            sh """
                docker rmi ${DOCKER_IMAGE}:${BUILD_NUMBER} || true
                docker rmi ${DOCKER_IMAGE}:latest || true
                docker system prune -f || true
            """
            echo "✅ Docker cleanup done"
        }

        success {
            echo "==============================="
            echo " ✅ BUILD SUCCESS!              "
            echo " Reports in S3: build-${BUILD_NUMBER}/"
            echo "==============================="
        }

        failure {
            echo "==============================="
            echo " ❌ BUILD FAILED!               "
            echo " Check console output above    "
            echo " Screenshots in: screenshots/  "
            echo "==============================="
        }
    }
}
