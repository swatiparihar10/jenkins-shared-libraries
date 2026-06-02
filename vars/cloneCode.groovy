def call(String repo,String branch){

    echo "Cloning code"

    git(
        url: repo,
        branch: branch
    )
}
