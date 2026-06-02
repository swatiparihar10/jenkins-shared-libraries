def call(){
  echo 'Building Docker image'

  sh 'whoami'
  sh 'docker --version'
  sh 'docker build -t notes-app:latest .'
}
