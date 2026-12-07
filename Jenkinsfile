pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        skipDefaultCheckout()
    }

    environment {
        COMPOSE_PROJECT_NAME = "tc-${env.BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git log -1 --oneline'
            }
        }

        stage('Build (container 1)') {
            steps {
                sh 'docker compose -f docker-compose.build.yml up --exit-code-from build'
            }
            post {
                always {
                    sh 'docker compose -f docker-compose.build.yml down --remove-orphans'
                }
            }
        }

        stage('Test (container 2)') {
            steps {
                sh 'docker compose -f docker-compose.test.yml up --exit-code-from test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                    sh 'docker compose -f docker-compose.test.yml down --remove-orphans'
                }
            }
        }
    }
}
