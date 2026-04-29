pipeline {
    agent any

    environment {
        APP_NAME = 'jenkins-demo'
        APP_VERSION = '1.0.0'
    }

    stages {

        stage('Checkout') {
            steps {
                echo "Stage 1: Checking out code..."
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo "Stage 2: Building project..."
                sh '''
                export PATH="/opt/homebrew/bin:/opt/homebrew/opt/openjdk/bin:$PATH"
                mvn -version
                mvn clean compile
                '''
            }
        }

        stage('Test') {
            steps {
                echo "Stage 3: Running tests..."
                sh '''
                export PATH="/opt/homebrew/bin:/opt/homebrew/opt/openjdk/bin:$PATH"
                mvn test
                '''
            }
        }
    }
}