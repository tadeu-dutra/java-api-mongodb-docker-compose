# Java API Mongo DB app using Docker Compose

This is a Java app using Docker Compose

Container orchestration is something that might help you when you have to handle with multiple containers. For the sake of simplicity, in this project we are going to have only two machines: one database server and one Java API, but we are going to use Docker Compose though.
Docker compose uses a configuration file in the YAML pattern named docker-compose.yaml, this file describes how each Container will be run.
Each described container is downloaded (via docker pull) and built (via docker build).

Full Docker Compose documentation can be found here: https://docs.docker.com/compose/.

Stack
- Spring Framework: Spring API to create and retrieve database data (project name: test-api)
- Initial dependencies: Spring Boot Web Starter, Spring Data MongoDB
