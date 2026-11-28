
pipeline {
    agent any

    tools {
        maven 'maven'
    }
<<<<<<< HEAD


=======
    
>>>>>>> aabb6006afa7e93b2cea536172f50c23bf99af49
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

<<<<<<< HEAD
        stage('Build Package') {
=======
        stage('Maven Compile') {
>>>>>>> aabb6006afa7e93b2cea536172f50c23bf99af49
            steps {
                echo 'Building Spring Boot application...'

                sh 'mvn clean compile -DskipTests'

                echo 'Maven Compile completed successfully!'
            }
<<<<<<< HEAD
        }   
=======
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
>>>>>>> aabb6006afa7e93b2cea536172f50c23bf99af49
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
