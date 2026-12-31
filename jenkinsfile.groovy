pipeline {
    agent any 
    stages {
        stage ('PULL') {
            steps {
                git branch: 'main', url: 'https://github.com/jambhulkarcloudblitz-alt/CDEC-studentapp.git'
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