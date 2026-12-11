pipeline {
  agent any
  parameters {
    choice(name: 'MARKET', choices: ['znz', 'dnr', 'pwt'],
           description: 'Which market ConfigMap to deploy (the image itself is market-agnostic)')
  }
  stages {
    stage('Build') {
      steps {
        // One image, no profile baked in. Profile is chosen at runtime by the ConfigMap.
        sh 'mvn -B -DskipTests spring-boot:build-image -Dspring-boot.build-image.imageName=hello-market:0.0.1'
      }
    }
    stage('Deploy market') {
      steps {
        echo "Deploying with market profile: ${params.MARKET}"
        // Applies the chosen market's ConfigMap, then the deployment, then restarts
        // so Spring re-reads SPRING_PROFILES_ACTIVE at startup.
        sh """
          kubectl apply -f k8s/configmap-${params.MARKET}.yaml
          kubectl apply -f k8s/deployment.yaml
          kubectl rollout restart deployment/hello-market -n default
        """
      }
    }
  }
}
