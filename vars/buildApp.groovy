def call() {

    echo "========================================"
    echo "Starting Maven Build"
    echo "Executing from Jenkins Shared Library"
    echo "========================================"

    sh 'mvn -B clean package'

    echo "========================================"
    echo "Maven Build Completed Successfully"
    echo "========================================"
}
