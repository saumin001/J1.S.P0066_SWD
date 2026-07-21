# Car Showroom – MVC

Java console application for J1.S.P0066. Compatible with JDK 8+.

## Run

```powershell
mvn clean compile exec:java -Dexec.mainClass=vn.edu.fpt.carshowroom.Main
```

If Maven Exec Plugin is unavailable, compile and run directly:

```powershell
javac -d target/classes (Get-ChildItem -Recurse src/main/java/*.java).FullName
java -cp target/classes vn.edu.fpt.carshowroom.Main
```

The UML sources are in `docs/`. Use them as the specification when drawing the required diagrams in Visual Paradigm.
