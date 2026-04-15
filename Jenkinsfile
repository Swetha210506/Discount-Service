pipeline {
    agent any

    environment {
        DOCKER_IMAGE = "swethasakthivel06/discountservice:latest"
    }

    stages {
        stage("Clone Repository") {
            steps {
                git branch: "main",
                    url: "https://github.com/Swetha210506/Discount-Service.git"
            }
        }

        stage("Build with Maven") {
            steps {
                bat "mvn clean package"
            }
        }

        stage("Run JUnit Tests") {
            steps {
                bat "mvn test"
            }
        }
    }
}