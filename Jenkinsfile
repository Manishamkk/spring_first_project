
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
                    credentialsId: 'github-token',
                    url: 'https://github.com/Manishamkk/spring_first_project.git'
                )
            }
        }

        stage('Build Package') {
            steps {
                echo 'Building Spring Boot application...'

                sh 'mvn clean package -DskipTests'

                echo 'Build completed successfully!'
            }
        }   
    }

    post {
        success {
            echo '========================================'
            echo 'Pipeline Successful!'
            echo '========================================'
        }

        failure {
            echo 'Pipeline Failed! Check Console Output.'
        }
    }
}
