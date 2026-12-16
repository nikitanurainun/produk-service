pipeline {
    agent {
        label 'windows'
    }

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Mengambil source code Produk Service'
                checkout scm
            }
        }

        stage('Environment Check') {
            steps {
                bat 'java -version'
                bat 'git --version'
                bat 'docker --version'
            }
        }

        stage('Build') {
            steps {
                echo 'Build Produk Service'
                bat 'mvnw.cmd clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing Produk Service'
                bat 'mvnw.cmd test'
            }
        }

        stage('Package') {
            steps {
                echo 'Membuat file JAR'
                bat 'mvnw.cmd package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Produk Service CI Automation SUCCESS!'
        }

        failure {
            echo 'Produk Service Pipeline FAILED!'
        }

        always {
            echo 'Produk Service Pipeline Finished.'
        }
    }
}