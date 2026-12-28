// Helio certification: the Jenkins build of one exact commit. It compiles, tests and packages a small
// Java example. It deploys nothing and uses no credentials.
pipeline {
  agent { label 'linux' }
  options { timeout(time: 5, unit: 'MINUTES') }
  parameters {
    string(name: 'GIT_COMMIT_SHA', defaultValue: 'main', description: 'The commit to build. Helio gives the exact commit of the release.')
    string(name: 'HELIO_CORRELATION_ID', defaultValue: '', description: 'Set by Helio when it starts the build')
  }
  stages {
    stage('Check commit') {
      steps {
        sh '''
          set -eu
          have=$(git rev-parse HEAD)
          case "$GIT_COMMIT_SHA" in
            main) ;;
            *) [ "$have" = "$GIT_COMMIT_SHA" ] || { echo "Checked out $have, not $GIT_COMMIT_SHA"; exit 1; } ;;
          esac
          echo "Building commit $have"
        '''
      }
    }
    stage('Compile') { steps { sh 'rm -rf out && mkdir -p out/classes out/test && javac -d out/classes demo-app/src/*.java && javac -cp out/classes -d out/test demo-app/test/*.java' } }
    stage('Test')    { steps { sh 'java -cp out/classes:out/test PremiumCalculatorTest' } }
    stage('Package') {
      steps {
        sh 'jar --create --file out/demo-app.jar --main-class PremiumCalculator -C out/classes . && java -jar out/demo-app.jar && cd out && sha256sum demo-app.jar > demo-app.jar.sha256 && cat demo-app.jar.sha256'
        archiveArtifacts artifacts: 'out/demo-app.jar,out/demo-app.jar.sha256'
      }
    }
  }
}
