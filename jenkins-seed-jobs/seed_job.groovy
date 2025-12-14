createJobs('Example')
createJobs('Example2')
           
def createJobs(String appName) {
	folder(appName) {
    displayName(appName)
      description("Folder zawierający buildy dla ${appName}")
}

// Job 1: Build and Deploy to DEV
job("${appName}/Build and deploy to DEV") {
    steps {
        shell('echo "Building and deploying to DEV..."')
    }
}

// Job 2: Deploy to DEV
job("${appName}/Deploy to DEV") {
    steps {
        shell('echo "Deploying to DEV..."')
    }
}

// Job 3: Deploy to TEST
  job("${appName}/Deploy to TEST") {
    steps {
        shell('echo "Deploying to TEST..."')
    }
}
}
