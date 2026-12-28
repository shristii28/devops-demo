pipeline {
  agent any
  environment {
    IMAGE = "YOUR_DOCKERHUB_USERNAME/devops-demo:${BUILD_NUMBER}"
    KUBECONFIG = "/var/lib/jenkins/.kube/config"
  }
  stages {
    stage('Build and Test') { steps { sh 'mvn clean package' } }
    stage('Docker Build')   { steps { sh 'docker build -t $IMAGE .' } }
    stage('Push') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub',
            usernameVariable: 'U', passwordVariable: 'P')]) {
          sh 'echo $P | docker login -u $U --password-stdin'
          sh 'docker push $IMAGE'
        }
      }
    }
    stage('Deploy') {
      steps {
        sh 'sed "s|IMAGE_NAME|$IMAGE|" k8s.yaml | kubectl apply -f -'
        sh 'kubectl rollout status deployment/demo'
      }
    }
  }
}
