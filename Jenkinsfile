pipeline {
    agent any

    stages {

        stage('Checkout Code') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/Sudhir-Atkire/CI_CD_Test.git'
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t ci-cd-test-app .'
            }
        }

        stage('Docker Run') {
            steps {
                bat 'docker rm -f ci-cd-test || echo container_not_running'
                bat 'docker run -d -p 9090:9090 --name ci-cd-test ci-cd-test-app'
            }
        }
    }
}
