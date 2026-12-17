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

        stage('Docker Build') {
            steps {
                echo 'Membuat Docker Image Produk Service'
                bat 'docker build -t abl-cicd/produk-service:latest .'
            }
        }

        stage('Docker Image Verification') {
            steps {
                echo 'Memeriksa Docker Image Produk Service'
                bat 'docker image inspect abl-cicd/produk-service:latest --format "{{.Id}}"'
            }
        }
    }

    post {
        success {
            echo 'Produk Service CI and Docker Build SUCCESS!'
        }

        failure {
            echo 'Produk Service Pipeline FAILED!'
        }

        always {
            echo 'Produk Service Pipeline Finished.'
        }
    }
}