pipeline {

    agent any

    tools {
        maven 'maven'
    }

    environment {
        GIT_TAG = "v1.0.${BUILD_NUMBER}"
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

        stage('Build') {
            steps {

                echo 'Building Spring Boot First Application...'

                sh 'mvn clean package -DskipTests'

                echo 'Build completed successfully!'
            }
        }

        stage('Git Tag') {
            steps {

                echo "Creating Git Tag: ${GIT_TAG}"

                withCredentials([
                    usernamePassword(
                        credentialsId: 'github-token',
                        usernameVariable: 'GIT_USERNAME',
                        passwordVariable: 'GIT_PASSWORD'
                    )
                ]) {

                    sh '''
                        git config user.name "Manisha Kadam"
                        git config user.email "your-email@gmail.com"

                        # Remove local tag if it already exists
                        git tag -d "${GIT_TAG}" 2>/dev/null || true

                        # Create annotated Git tag
                        git tag -a "${GIT_TAG}" -m "Release ${GIT_TAG}"

                        # Push tag to GitHub
                        git push https://${GIT_USERNAME}:${GIT_PASSWORD}@github.com/Manishamkk/spring_first_project.git "${GIT_TAG}"
                    '''
                }

                echo "Git Tag ${GIT_TAG} created and pushed successfully!"
            }
        }

        stage('Docker Build') {
            steps {

                echo 'Building Docker Image...'

                sh '''
                    docker build -t spring-first-project:latest .
                '''

                echo 'Docker Build stage successful!'
            }
        }

        stage('Docker Run') {
            steps {

                echo 'Starting Docker Container...'

                sh '''
                    docker stop spring-first-project || true

                    docker rm spring-first-project || true

                    docker run -d \
                        -p 8085:8082 \
                        --name spring-first-project \
                        spring-first-project:latest
                '''

                echo 'Docker Container started successfully!'
            }
        }
    }

    post {

        success {
            echo 'Build successful!'
            echo "Git Tag: ${GIT_TAG}"
        }

        failure {
            echo 'Build failed!'
        }
    }
}