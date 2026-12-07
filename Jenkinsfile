pipeline {
    agent any

    environment {
        PATH = "C:\\Program Files\\Docker\\Docker\\resources\\bin;${env.PATH}"
    }

    stages {
        stage('Build (container Docker)') {
            steps {
                bat 'docker compose -p conversor -f docker-compose.build.yml run --rm build'
            }
        }
        stage('Test (container Docker)') {
            steps {
                bat 'docker compose -p conversor -f docker-compose.test.yml run --rm test'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
    }
}