pipeline {

    agent any

    tools {
        maven 'maven'
    }

    environment {
        GIT_TAG = "v1.0.${BUILD_NUMBER}"
        IMAGE_NAME = "spring-first-project"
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

                        git tag -d "${GIT_TAG}" 2>/dev/null || true

                        git tag -a "${GIT_TAG}" \
                            -m "Release ${GIT_TAG}"

                        git push \
                            https://${GIT_USERNAME}:${GIT_PASSWORD}@github.com/Manishamkk/spring_first_project.git \
                            "${GIT_TAG}"
                    '''
                }

                echo "Git Tag ${GIT_TAG} created and pushed successfully!"
            }
        }

        stage('Docker Build') {
            steps {

                echo "Building Docker Image: ${IMAGE_NAME}:${GIT_TAG}"

                sh '''
                    docker build \
                        -t ${IMAGE_NAME}:${GIT_TAG} .

                    docker tag \
                        ${IMAGE_NAME}:${GIT_TAG} \
                        ${IMAGE_NAME}:latest
                '''

                echo "Docker Image ${IMAGE_NAME}:${GIT_TAG} created successfully!"
                echo "Docker Image ${IMAGE_NAME}:latest created successfully!"
            }
        }

        stage('Docker Run') {
            steps {

                echo "Starting Docker Container using ${IMAGE_NAME}:${GIT_TAG}"

                sh '''
                    docker stop spring-first-project || true

                    docker rm spring-first-project || true

                    docker run -d \
                        -p 8085:8082 \
                        --name spring-first-project \
                        ${IMAGE_NAME}:${GIT_TAG}
                '''

                echo 'Docker Container started successfully!'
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
