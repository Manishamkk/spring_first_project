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

        


stage('SonarQube Static Code Analysis') {
    steps {
        echo 'Starting SonarQube Static Code Analysis...'

        withSonarQubeEnv('SonarQube') {
            sh '''
                mvn -B clean verify \
                org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                -Dsonar.projectKey=spring_first_project \
                -Dsonar.projectName=spring_first_project
            '''
        }

        echo 'SonarQube analysis completed successfully!'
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
            echo 'Pipeline Failed!'
        }
    }
}
