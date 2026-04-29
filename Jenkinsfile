pipeline {
    agent any

    tools {
        // Make sure "Maven_3.9" and "JDK_11" are configured in Jenkins > Global Tool Configuration
        maven 'Maven_3.9'
        jdk   'JDK_11'
    }

    environment {
        APP_NAME    = 'jenkins-demo'
        APP_VERSION = '1.0.0'
    }

    stages {

        stage('Checkout') {
            steps {
                echo '📥 Stage 1: Checking out source code from Git...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo '🔨 Stage 2: Compiling the Java source code...'
                sh 'mvn clean compile -B'
            }
        }

        stage('Test') {
            steps {
                echo '🧪 Stage 3: Running JUnit 5 unit tests...'
                sh 'mvn test -B'
            }
            post {
                always {
                    // Publish JUnit test results in Jenkins UI
                    junit 'target/surefire-reports/*.xml'
                    echo '📊 Test reports published!'
                }
            }
        }

        stage('Code Quality Check') {
            steps {
                echo '🔍 Stage 4: Checking code quality...'
                // Runs verify lifecycle which includes checkstyle if configured
                sh 'mvn verify -DskipTests -B'
            }
        }

        stage('Package') {
            steps {
                echo '📦 Stage 5: Packaging application into JAR...'
                sh 'mvn package -DskipTests -B'
            }
            post {
                success {
                    echo "✅ JAR created: target/${APP_NAME}-${APP_VERSION}.jar"
                    // Archive the JAR as a build artifact in Jenkins
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Archive Reports') {
            steps {
                echo '📁 Stage 6: Archiving test reports...'
                // Archive surefire HTML reports
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/surefire-reports',
                    reportFiles: '*.txt',
                    reportName: 'Test Report'
                ])
            }
        }
    }

    post {
        success {
            echo """
            ============================================
            ✅  BUILD SUCCESSFUL
            App     : ${env.APP_NAME} v${env.APP_VERSION}
            Job     : ${env.JOB_NAME}
            Build # : ${env.BUILD_NUMBER}
            ============================================
            """
        }
        failure {
            echo """
            ============================================
            ❌  BUILD FAILED
            Job     : ${env.JOB_NAME}
            Build # : ${env.BUILD_NUMBER}
            Check the console output for details.
            ============================================
            """
        }
        always {
            echo '🧹 Cleaning up workspace...'
            cleanWs()
        }
    }
}
