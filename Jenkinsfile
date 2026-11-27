pipeline {

    agent any

    tools {
        maven 'maven'
    }
    
    stages {

        stage('Checkout') {
            steps {

                echo 'Checking out code from GitHub...'

                git(
                    branch: 'main',
                    url: 'https://github.com/Manishamkk/spring_first_project.git'
                )
            }
        }

        stage('Maven Compile') {
            steps {

                echo 'Building Spring Boot First Application...'

                sh 'mvn clean compile -DskipTests'

                echo 'Maven Compile completed successfully!'
            }
        }

            stage('Junit Test') {
            steps {

                echo 'Building Spring Boot First Application...'

                sh 'mvn test'

                echo 'Junit Test completed successfully!'
            }
        }
    }

    post {

        success {
            echo '========================================'
            echo 'Pipeline Successful!'
            echo "Git Tag      : ${GIT_TAG}"
            echo "Docker Image : ${IMAGE_NAME}:${GIT_TAG}"
            echo "Latest Image : ${IMAGE_NAME}:latest"
            echo '========================================'
        }

        failure {
            echo 'Pipeline Failed!'
        }
    }
}
