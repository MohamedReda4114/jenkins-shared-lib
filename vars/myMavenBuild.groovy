def call() {
    echo "Running Maven Build from Shared Library..."
    sh 'mvn clean package -DskipTests'
}
