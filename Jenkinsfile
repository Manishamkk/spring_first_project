
pipeline {
    agent any

    tools {
        maven 'maven'
    }

    stages {

        // 1. Checkout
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

        // 2. Maven Compile
        stage('Maven Compile') {
            steps {
                echo 'Building Spring Boot application...'

                sh 'mvn clean compile -DskipTests'

                echo 'Maven Compile completed successfully!'
            }
        }

        // 3. JUnit Test
        stage('JUnit Test') {
            steps {
                echo 'Running JUnit test cases...'

                sh 'mvn test'

                echo 'JUnit Test completed successfully!'
            }
        }

        // 4. SonarQube Analysis
        stage('SonarQube Static Code Analysis') {
            steps {
                echo 'Starting SonarQube analysis...'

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
            echo 'Pipeline Failed! Check Console Output.'
        }
    }
}
