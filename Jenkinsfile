pipeline {

    agent any

    tools {
        maven 'maven'
    }
    
    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Manishamkk/spring_first_project.git'
            }
        }

    }
      

    stage('Build') {
            steps {
                echo 'Building Spring Boot First Application...'
                sh 'mvn clean package -DskipTests'
            }
        }

    post {
        success {
            echo 'Build and deployment successful!'
        }

        failure {
            echo 'Build or deployment failed!'
        }
    }
}