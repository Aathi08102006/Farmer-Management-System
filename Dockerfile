# Use Java 21
FROM eclipse-temurin:21-jdk

# Create working directory
WORKDIR /app

# Copy source code
COPY src ./src

# Compile Java files
RUN mkdir -p out && javac -d out src/Main.java src/irrigation/*.java src/model/*.java src/service/*.java

# Run Java application
CMD ["java", "-cp", "out", "src.Main"]
