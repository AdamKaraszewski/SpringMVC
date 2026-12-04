# SpringMVC - configuration
Spring MVC projects for educational purposes.

This project presents a simple web application, which is build using spring MVC and xml configuration.

```text
main
|_src
| |_main
|   |_java
|   |  |_com
|   |     |_example
|   |        |_controllers
|   |           |_HelloController.java 
|   |_resources 
|   |_webapp
|      |_WEB-INF
|         |_web.xml
|         |_spring
|         |  |_DispatcherServlet-context.xml
|         |  |_data-access.xml
|         |  |_services-context.xml
|         |_jsp
|            |_welcome.jsp
|_tests
   |_java
      |_SpringContextAndJpaRepositoriesIntegrationTests
```

## pom.xml file configuration

### 1. packaging as war
Our project will be packaged as a war file. The following line is required in pom.xml. It tells maven that we want war
archive as a result of build.

```xml
<packaging>war</packaging>
```

### 2. spring-mvc dependency
Our project is based on spring-mvc library. This library provides a number of helpful utilities for mvc app.
To add this library, we need to use following dependency in our code:

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-webmvc</artifactId>
    <version>7.1.0-M2</version>
</dependency>
```

### 3. jakarta.servlet dependency
In the project we use Dispatcher Servlet, which is responsible for handling HTTP request. To register dispatcher servlet
we need following dependency:

```xml
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.1.0</version>
    <scope>provided</scope>
</dependency>
```

This dependency is marked as provided, because servlet container (tomcat 11 provides jakarta.servlet 6.1 - from tomcat 
documentation).

### 4. JSTL - Jakarta Standard Tag Library 
JSTL (Jakarta Standard Tag Library) provides a set of jsp tags (e.g. `c:for, c:if`).

```xml
<dependency>
    <groupId>jakarta.servlet.jsp.jstl</groupId>
    <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
    <version>3.0.2</version>
</dependency>

<dependency>
    <groupId>org.glassfish.web</groupId>
    <artifactId>jakarta.servlet.jsp.jstl</artifactId>
    <version>3.0.1</version>
</dependency>
```

### 5. Hibernate - jpa provider (it includes jpa annotations)

```xml
<dependency>
    <groupId>org.hibernate.orm</groupId>
    <artifactId>hibernate-core</artifactId>     
    <version>7.4.17.Final</version>
</dependency>
```

### 7. Spring Data JPA
Spring Data JPA is a set of libraries that provides helpful utilities for DB integration (JPA Repositories).

```xml
<dependency>
    <groupId>org.springframework.data</groupId>
    <artifactId>spring-data-jpa</artifactId>
    <version>4.2.0-RC1</version>
    <scope>compile</scope>
</dependency>
```

### 6. H2 in memory database
H2 is a lightweight in memory DB. This DB is used for storing data. In this project H2 works in Embedded mode. This dependency
includes JDBC H2 driver.

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <version>2.5.252</version>
</dependency>
```

### 7. JUnit 

JUnit provides sets of utilities for code testing (e.g. @Test)

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.14.4</version>
    <scope>test</scope>
</dependency>
```

### 8. Spring Test

Spring test package provides utilities, that allows creating tests that depend on Spring Context.

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-test</artifactId>
    <version>7.1.0</version>
    <scope>test</scope>
</dependency>
```

## web.xml file configuration

### 1. registering Dispatcher Servlet and binding with '/' path
Dispatcher Servlet is a front controller, which is responsible for handling all incoming HTTP requests. We need to bind 
Dispatcher Servlet with path /. It means that every HTTP requests will be processed by Dispatcher Servlet.
By default, <servlet-name>-servlet.xml file is read. We can change the location and name of this file using <init-param> 
tag.

```xml
<servlet>
    <servlet-name>DispatcherServlet</servlet-name>
    <servlet-class>org.springframework.web.servlet.DispatcherServlet</servlet-class>
    <init-param>
        <param-name>contextConfigLocation</param-name>
        <param-value>/WEB-INF/spring/DispatcherServlet-context.xml</param-value>
    </init-param>
    <load-on-startup>1</load-on-startup>
</servlet>

<servlet-mapping>
<servlet-name>DispatcherServlet</servlet-name>
<url-pattern>/</url-pattern>
</servlet-mapping>
```

### 2. register servlet for H2

In project H2 database is used. H2 provides web console for managing database. To make this console available we need to
define H2 servlet. H2 provides `org.h2.server.web.JakartaWebServlet`. This servlet lets the H2 Console be used in a 
standard servlet container such as Tomcat or Jetty.

```xml
<servlet>
    <servlet-name>H2Console</servlet-name>
    <servlet-class>org.h2.server.web.JakartaWebServlet</servlet-class>
    <load-on-startup>1</load-on-startup>
</servlet>
```

## DispatcherServlet-context.xml configuration

### 1. enabling spring-webmvc utilities 

Firstly, we need to 'unlock' spring-webmvc utilities (e.g. annotations)

```xml
<mvc:annotation-driven />
```

### 2. component scan (looking for @Controller classes)

In our application I will use spring beans annotated with @Component. Component beans are responsible for processing
HTTP requests. Controllers get request from Dispatcher Servlet. To instantiate these controllers I need to show Spring
the package with my controllers definitions.

```xml
<context:component-scan base-package="com.example.controllers"/>
```

### 3. InternalResourceViewResolver bean creation

InternalResourceViewResolver is responsible for translate logical view/template name to it is physical instance. It lets
us using easier and more logical template names in code.

```xml
<bean class="org.springframework.web.servlet.view.InternalResourceViewResolver">
    <property name="prefix" value="/WEB-INF/jsp/"/>
    <property name="suffix" value=".jsp"/>
</bean>
```

### 4. HelloController.java configuration

HelloController is a simple controller bean. This class is annotated with `@Controller` - this mean spring register it as
a Spring Bean and is responsible for its lifecycle. 

Annotation `@RequestMapping("/")` says that every HTTP request with localhost:8080/SpringMVC/ is processed by this controller

The last important feature is `return "welcome"`. This return statement says that method should send welcome template.
InternalResourceViewResolverBean is responsible for map this name into correct template (`welcome.jsp`).

### 5. multiple spring context configuration files

Spring bases on IoC architecture. If we want to create spring bean (spring manages lifecycle of this object) we need to
declare it. In this project I would like to use xml-based declaration. [Point 3](#3-internalresourceviewresolver-bean-creation)
shows `InternalResourceViewResolver` bean declaration. This bean is part of spring MVC. I would like to create more beans.
Some of them are responsible for Data layer (connection with DB, DAO's, transactions management) and some for service layer. 
I would like to create new separate context files for data layer -> `data-access.xml` and for service layer -> `services-context.xml`
It's very important to include those files in `DispatcherServlet-context.xml` using following tag:

```xml
<import resource="/services-context.xml" />
<import resource="/data-access.xml" />
```

## data-access.xml configuration

data-access.xml provides declarations of beans and directives for DB connection.

### 1. jdbc namespace

In this file new xml tags wil be used. These tags are part of jdbc schema:

```xml
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:jdbc="http://www.springframework.org/schema/jdbc"
       xsi:schemaLocation="
       http://www.springframework.org/schema/beans https://www.springframework.org/schema/beans/spring-beans.xsd
       http://www.springframework.org/schema/jdbc http://www.springframework.org/schema/jdbc/spring-jdbc.xsd">
```

### 2. database initialization - EmbeddedDatabaseFactoryBean (spring jdbc)

`EmbeddedDatabaseFactoryBean` bean is responsible for creating DB and running scripts. `type='H2'` indicates jdbc driver.
It will automatically attempt to find this driver in classpath. This creates SimpleDataSource without pooling. This datasource
can be injected to other beans.

```xml
<jdbc:embedded-database id="dataSource" type="H2" />
```

### 3. EntityManagerFactory configuration

`LocalEntityManagerFactoryBean` is used for creating `EntityManager` instances. It will automatically inject persistence
context into repositories beans. Defining `LocalEntityManagerFactroyBean` we need to specify some parameters:

- `dataSource` - specifies which dataSource should be used to configuring database. In this project `<jdbc:embedded-database id="dataSource" type="H2" />`
creates SimpleDataSource,


- `jpaVendorAdapter` - bean which is used for specifying Hibernate properties,


- `packageToScan` - specifies the package (and it's subpackages) that need to be scanned for registering `@Entity` classes.

```xml
<bean id="entityManagerFactory" class="org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean">
        <property name="dataSource" ref="dataSource" />
        <property name="jpaVendorAdapter">
            <bean class="org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter" />
        </property>
        <property name="jpaProperties">
            <props>
                <prop key="hibernate.dialect">
                    org.hibernate.dialect.H2Dialect
                </prop>
                <prop key="hibernate.show_sql">true</prop>
                <prop key="format_sql">false</prop>
                <prop key="hibernate.hbm2ddl.auto">create-drop</prop>
            </props>
        </property>
        <property name="packagesToScan">
            <list>
                <value>com.example</value>
            </list>
        </property>
</bean>
```

### Transaction management 

We need to bind dataSource with transaction manager.

```xml
<bean id="txManager" class="org.springframework.orm.jpa.JpaTransactionManager">
    <property name="dataSource" ref="dataSource" />
</bean>
```

Then we need to activate @Transactional annotation.

```xml
<tx:annotation-driven transaction-manager="txManager" />
```

## Integration tests 

There is a SpringContextAndJpaRepositoriesTest class in the project. This class will be used for testing Jpa Repositories.
Spring framework provides Spring Context that is responsible core element of this framework. We need to provide this context
to tests. 

## Tomcat (servlet container) configuration and starting developer instance

I will run this project on my local machine. This machine has tomcat 11 instance. 
In my developer environment I have two tomcat folders:
- unziped tomcat from official website (v11.0.24) (CATALINA_HOME)
- CATALINA BASE with startup.bat and shutdown.bat (server.xml `Connector port="8080"`)

```
$CATALINA_BASE\bin> .\startup.bat
```

It sets CATALINA_BASE environment variable and runs CATALINA_BASE\bin\startup.bat

## Build and deploy project on developer environment

To build project it required to run this command:

```
mvn clean install
```

After successful build new folder 'target' should appear. This folder contains war archive: SpringMVC.war

To deploy app you should copy SpringMVC.war into $CATALINA_BASE\webapps folder. Tomcat should automatically detect
deployed app.

In browser type:

```text
http://localhost:8080/SpringMVC/
```

# Database diagram



