1. WHAT THIS PROJECT COVERS ?
	1.1 Bean creation through @Component and @Bean
	1.2 A configuration file 
	1.3 Usage of IOC container annotations 
		1.3.1 @Component / @Component("..")
		1.3.2 @Bean / @Bean("..")
		1.3.3 @Configuration
		1.3.4 @ComponentScan()
		1.3.4 @Value("..")
		1.3.5 @AutoWired
		1.3.6 @Lazy
	1.4 Value Injection
		1.4.1 Field/Variable value injection
		1.4.2 Method value injection
		1.4.3 Constructor value injection
	1.5 Dependency Injection
		1.5.1 Field/Variable dependency injection
		1.5.2 Setter dependency injection
		1.5.3 Constructor dependency injection
	1.6 Working with properties file
	1.7 Dependency Injection w.r.t interface
	

--------------------------------------------------------------------------------------------------

WHAT WE DID TODAY (10/12/2026)
@lazy :----------
Whats happening was when we were using @component and @bean a new object
was getting instatiated even if they have no use .
Therefore we used @lazy annotation so it avoided instantiating objects
until it is said so .

Renaming the object reference in @component and @bean :-----------
When renamed a new object is created with different reference name so
even if we got same type objects, we can create multiple new objects or
same type having different reference .

WHAT I DID EXTRA ?

What i wanted was i wanted to see what the
beanDefinitionMap(ConcurrentHashMap) contains at the time the spring
core executes .

therefore i got 3 loops they works differently : -
1. 1st loop : ITERATES THROUGH THE SINGLETONOBJECTS CACHE TO RETURN ONLY ALREADY-INSTANTIATED OBJECTS IN MEMORY WITHOUT CREATING NEW ONES.
2. 2nd loop : IT SHOWS ONLY CREATED OBJECTS DOSENT INSTANTIATE NEW OBJECTS
3. 3rd loop : IT SHOWS WHATS INSIDE BEAN DEFINITION MAP(ConcurrentHashMap) DOSENT INSTANTIATE ANY OBJECTS AT ALL IT SHOWS THE BLUEPRINT THAT WAS CREATED AT THE START	


------------------------------------------------------------------------------------------------------

WHAT WE DID ? (9/12/2026)
Started out first creation of object using Spring core / IOC container .

In here we created :-------
1. beans package
	1.1 Demo.java
	1.2 NotReachable.java
	1.3 Test1.java
	1.4 Test2.java
2. config package
	2.1 IocConfiguration
3. mains package
	3.1 DemoIoc1

@bean working cases :------
1. lets assume we are using same method for object instantiation without
   giving them their own reference then it adds same name as the
   reference in the internal cache.
	1.1 if that @bean is present in a normal @component class and
		another one in the configuration class then THE OBJECT
		OF CONFIGURATION CLASS IS GIVEN PRIORITY AS IT IS THE
		HIGHEST AUTHORITY AND GETS THE HIGHEST PRIORITY COMPARED
		TO OTHER CLASSES.
	1.2 if we have multiple config classes with same methods with
		same reference then , AS ALL OF THEM HAVE THE SAME
		PRIORITY THE ONE EXECUTED AT LAST GETS PRIORITY .
	1.3 if that @bean is present in multiple @component classes then
		Spring itself is overwriting the entry in its internal
		registry—so whichever class Spring
		scans last, gets the priority

AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext (....); :-------
1. AnnotationConfigApplicationContext is strictly for standalone (non-web) Java applications—web applications use web-aware variants instead.
2. In here we can pass multiple no of configuration classes .
3. It executes first to start the spring core execution and creates IoC
   container .
4. And then it goes to provided configuration class(es) .

@configuration :------
1. We can have multiple configuration classes.

@componentscan(...) :------
1. Scans for files in the provided location like
	1.1 (basePackages = ".., ..., .." ) : package location(s)
	1.2 () : checks in same package the file using @componentscan is
	present in
	1.3 (basePackageClasses = .., ..., .. ) : actual class reference(s)

The flow :------
1. we execute the main method it contains " AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext (....); "
2. it's (AnnotationConfigApplicatinContext) creates the empty internal caches (uses ConcurrentHashMap) inside IoC Container (DefaultListableBeanFactory), registers config class provided in the parameter , and then triggers refresh() to read that configuration and populate the caches.
3. After the excution of the object it takes us to config class the
   class has the @componentscan and @configuration
4. The @componentscan scans the location provided and creates the object
   if @bean present in there it also executes those .
   
   
------------------------------------------------------------------------------------------------------------
 
WHAT WE DID (12/12/2026)?
 
1. Today we covered value injection and dependency injection
2. Value Injection we worked with
	2.1 used when we want to inject values into bean object
	2.2 used @Value("value") 
	2.3 Types
		2.3.1 Field/Variable value injection, @Value on top of variable 
		2.4.1 Setter value injection, @Value on top of Setter
		2.5.1 Constructor value injection, @Value along with the parameter of constructor
3. Dependency Injection
	2.1 used when we want to inject objects into bean objects
	2.2 used @Autowired
	2.3 Types
		2.3.1 Field/Variable dependency injection, @Autowired on top of variable 
		2.3.2 Setter dependency injection, @AutoWired on top of setter
		2.3.3 Constructor dependency injection, we don't use @Autowired here, therefore we can use Lombok annotations such as @VarArgsConstructor (reason: point 4)
4. We can't use IOC container annotations and Lombok annotations together because lombok annotations create the codes by itself and we have no access to change it therefore we need to create our own .

WHAT I DID EXTRA :--
 
Properly formatted the files and packages in the project .
 

----------------------------------------------------------------------------------------------------------------

WHAT WE DID ? (14/12/26)

TOPICS :-
1. Used properties file to store and retrieve info from the properties file.
2. Dependency Injection w.r.t Interface

STORING AND RETRIVAL FROM PROPERTIES FILE  :-
1. Created a .properties file (location -> src/main/resources) and stored data inside it 
2. Passed the variables in @Value() through expression language -> ${...} eg: @Value("${...}") 
3. Added @PropertySource("classpath:SchemaConfig.properties") in the Configuration File so it would be able to access the properties file 
4. Created a Main class where we executed the code and printed the output stored inside the properties file

DEPENDENCY INJECTION W.R.T INTERFACE :-
1. Created an interface Engine
2. Created an implementation class Diesel Engine implements Engine
3. Created a Main and Train class 
4. From Main we called the Train class bean and used its bean to execute method switchOn().
5. Inside switchOn() it needs engine interface object but as we know we can create object of interface hence IOC container implicitly handles it by creating object of its suitable implementation class 
6. what ever is inside the method of that implementation class executes 	 

CUSTOM INIT() AND DESTROY() :-
1. Added Jakarta annotation api in pom.xml 
2. created custom method for init() and destroy() annotated those custom methods with @PostConstruct and @PreDestroy
3. we used this and the results were the custom init() executes first and then the business logic and then custom destroy() got executed 

NOTE: When Spring creates a bean, it follows a predefined lifecycle. It knows that:
- @PostConstruct marks a method to execute after dependency injection.
- @PreDestroy marks a method to execute before bean destruction.

PERSONAL CHANGES 
1. Stored packages dependencyInjectionCode and valueInjectionCode in the injection package


----------------------------------------------------------------------------------------------------------------

WHAT WE DID ? (16/12/26)

TOPICS :-
1. Use of @Qualifier and @Primary
2. @Qulaifier() is passed inside the constructor parameter or used on the @Qualifier("objName") Object Reference
3. @Primary is used on the top of class

REASON :-
1. What if interface had multiple implementations .
2. Then we try to create bean object of an interface , then which suitable implementation class bean object would be created by the IOC container
3. Hence we will take help of @Qualifier and @Priamry these provide to priority to the which implementation class would be called 

NOTE :-
1. These two annotations were used in the case of DependencyInjection w.r.t Interface 
2. If any one annotation is used then priority would be give to the one who holds the annotation
3. If both of the annotation used together then @Qualifier is given the highest priority


-----------------------------------------------------------------------------------------------------------------------
