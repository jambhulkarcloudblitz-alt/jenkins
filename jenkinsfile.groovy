pipeline {
    agent any 
    stages {
        stage ('PULL') {
            steps {
                echo 'pull success'
            }
        }
        stage ('BUILD') {
            steps {
                echo 'build success'
            }
        }
        stage ('TEST') {
            steps {
                echo 'test success'
            }
        }
        stage ('DEPLOY') {
            steps {
                echo 'deploy success'
            }
        }
    }
}