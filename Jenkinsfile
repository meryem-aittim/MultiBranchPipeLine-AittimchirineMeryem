pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {
        stage('Info') {
            steps {
                echo "Branche en cours : ${env.BRANCH_NAME}"
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        stage('Deploy') {
            when {
                branch 'main'
            }
            steps {
                echo 'Déploiement simulé (branche main uniquement)'
            }
        }
    }

    post {
        success { echo 'Pipeline réussi !' }
        failure { echo 'Pipeline échoué.' }
    }
}