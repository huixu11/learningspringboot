pipeline {
    agent any

    stages {
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -DskipTests package'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t intern-skill-demo .'
            }
        }
    }
}

