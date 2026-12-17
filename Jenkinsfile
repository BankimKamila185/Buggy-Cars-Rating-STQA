pipeline {
    agent any

    tools {
        maven 'Maven-3'
        jdk 'JDK-21'
    }

    environment {
        HEADLESS = 'true'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Selenium POM Tests') {
            steps {
                sh 'mvn clean test -Dheadless=${HEADLESS}'
            }
        }

        stage('Cypress E2E Test') {
            steps {
                dir('cypress') {
                    sh 'npm ci && npx cypress run'
                }
            }
        }

        stage('JMeter Load Tests') {
            steps {
                sh '''
                    mkdir -p target/jmeter-reports
                    if command -v jmeter >/dev/null 2>&1; then
                        jmeter -n -t jmeter/scenario1_browse_load.jmx -l target/jmeter-reports/scenario1.jtl
                        jmeter -n -t jmeter/scenario2_login_auth_load.jmx -l target/jmeter-reports/scenario2.jtl
                        jmeter -n -t jmeter/scenario3_overall_pagination_stress.jmx -l target/jmeter-reports/scenario3.jtl
                    else
                        echo "JMeter CLI not installed on agent; skipping JMeter execution"
                    fi
                '''
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/extent-reports/**, target/screenshots/**, target/logs/**, target/jmeter-reports/**', allowEmptyArchive: true
        }
    }
}
