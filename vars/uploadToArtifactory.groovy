def call(String artifactPath, String targetRepo) {
    rtUpload (
        serverId: 'jfrog-server',
        spec: """{
          "files": [
            {
              "pattern": "${artifactPath}",
              "target": "${targetRepo}"
            }
          ]
        }"""
    )

    rtPublishBuildInfo (
        serverId: 'jfrog-server'
    )
}

