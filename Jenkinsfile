
pipeline {

    agent any

    tools {
        maven 'Maven'
    }

    environment {
        DOCKER_IMAGE = 'student-management'
        DOCKER_CONTAINER = 'student-management-container'
        SONAR_PROJECT_KEY = 'Student-Management'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    withCredentials([
                        string(
                            credentialsId: 'student-management-sonarqube-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {
                        bat '''
                            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar ^
                            -Dsonar.projectKey=%SONAR_PROJECT_KEY% ^
                            -Dsonar.token=%SONAR_TOKEN%
                        '''
                    }
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %DOCKER_IMAGE% .'
            }
        }

        stage('Run Docker Container') {
            steps {
                bat '''
                    docker rm -f %DOCKER_CONTAINER% 2>NUL
                    docker run -d -p 8081:8080 --name %DOCKER_CONTAINER% %DOCKER_IMAGE%
                '''
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Student Management Pipeline completed successfully!'
        }

        failure {
            echo 'Student Management Pipeline failed. Check Console Output.'
        }
    }
}
