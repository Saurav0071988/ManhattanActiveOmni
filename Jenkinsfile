// Jenkins plugins:
def sapiToken
def gitInit(String apiToken, String repo) {
  sapiToken = apiToken
  print sapiToken
  sh "git remote set-url origin https://jcrew-ci:${apiToken}@github.com/JCrew-Engineering/${repo}.git"
  sh 'git --version'
  sh "git config --add remote.origin.fetch +refs/heads/*:refs/remotes/origin/*"
  sh "git config --global user.email 'devops@jcrew.com'"
  sh "git config --global user.name 'jcrew-ci'"
  sh "git fetch --no-tags"
}
,
pipeline {
    agent { label 'ue1weomautasp01' }
    environment {
      PATH = "C:\\WINDOWS\\SYSTEM32;C:\\Maven\\apache-maven-3.6.0\\bin;C:\\Program Files\\Git\\bin"
      GIT_API_TOKEN = credentials("github-personal-token")
    }

    stages {

        stage("Clean Install") {
           steps {
             script {
					//bat "mvn -X clean"
					bat "echo hello"
            }
			}
        } // end of stage

    

       stage("Test"){

           steps{
              script {
       		   try {
                     bat "mvn test -Dtest=MAO_OrderFulfillment"
		             bat "echo hello"
			    }
              catch (Exception err) { }
              }
            }
        }
 
		/*stage("Fico") {
              steps {
                script {
                  try {
                      bat "rmdir ..\\checkout /S /Q"
                  } catch (Exception err) {
                   
                  }
				   try {
				  bat 'mkdir ..\\checkout'
				     dir("..\\checkout")
              {
			    bat "git clone -b master https://jcrew-ci:${env.GIT_API_TOKEN}@github.com/JCrew-Engineering/fico-qa-automation.git"
				dir("fico-qa-automation") { 
				 bat "HFTcmdlineFico.bat $WORKSPACE"
				}
			  }
                }
				 catch (Exception err) {
                   
                  }
				  emailext body: 'Check console output at ', 
                    to: "venkatanarayana.savilla.CFT@jcrew.com", 
                    subject: 'Build failed in Jenkins:'  
            }
        }

        }*/
	}
    post {
      always {
        script {
          try {
		        publishHTML (target: [
                allowMissing: false,
                alwaysLinkToLastBuild: false,
                keepAll: true,
                reportDir: 'mao-qa-automation/Reports/',
                reportFiles: 'report.html',
                reportName: "Testing Report"
                ])
              // junit 'mao-qa-automation/target/surefire-reports/*.xml'
          } catch (Exception err) {

          }
        }

      }
  
    }
}
