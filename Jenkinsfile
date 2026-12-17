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
                bat 'docker compose version'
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

        stage('Deployment') {
            steps {
                echo 'Deployment Produk Service'

                bat 'docker tag abl-cicd/produk-service:latest arsitekturberbasislayanan-produk-service:latest'

                dir('D:/Semester 5/Arsitektur Berbasis Layanan') {
                    bat 'docker compose -p arsitekturberbasislayanan -f docker-compose.yaml up -d --no-deps --no-build --force-recreate produk-service'
                }
            }
        }

        stage('Health Check') {
            steps {
                echo 'Memeriksa kesehatan Produk Service'

                powershell '''
                    for ($i = 1; $i -le 30; $i++) {
                        try {
                            $response = Invoke-RestMethod `
                                -Uri "http://localhost:8081/actuator/health" `
                                -TimeoutSec 5

                            if ($response.status -eq "UP") {
                                Write-Host "Produk Service Health Check SUCCESS"
                                exit 0
                            }
                        } catch {
                            Write-Host "Produk Service belum siap"
                        }

                        Start-Sleep -Seconds 5
                    }

                    Write-Error "Produk Service Health Check FAILED"
                    exit 1
                '''
            }
        }
    }

    post {
        success {
            echo 'Produk Service CI/CD SUCCESS!'
        }

        failure {
            echo 'Produk Service CI/CD FAILED!'
        }

        always {
            echo 'Produk Service Pipeline Finished.'
        }
    }
}