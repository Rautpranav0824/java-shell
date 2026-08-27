import java.io.File;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);
        while(true) {

            System.out.print("$ ");

            String input = sc.nextLine();
            if(Objects.equals(input, "exit")){
                break ;
            } else if (input.startsWith("echo")) {
                System.out.println(input.substring(5));
            } else if (input.startsWith("type")) {
                String cmd = input.substring(5);
                System.out.println(type(cmd));
            } else if (getPath(input.split(" ")[0] )!= null ) {
                Process process = new ProcessBuilder(input.split(" ")).inheritIO().start() ;
                process.waitFor();

            } else if (input.startsWith("pwd")) {
                String workingDir = System.getProperty("user.dir");
                System.out.println(workingDir);
            } else{
                System.out.println(input + ": command not found");
            }


        }
    }

    public static String getPath(String command){
        String path = System.getenv("PATH");
        String[] pathDirs = path.split(":");

        for (String dir : pathDirs){
            File file = new File(dir,command);
            if(file.exists() && file.canExecute()){
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    public static String type(String command){
        String[] commands = {"exit", "echo", "type","pwd"};

        String path = System.getenv("PATH");
        String[] pathDirs = path.split(":");


        for (int i = 0; i < commands.length; i++) {
            if (commands[i].equals(command)) {
                return command + " is a shell builtin";
            }
        }

        for (int i =0 ; i< pathDirs.length ; i++){
            File file = new File(pathDirs[i] , command);
            if(file.exists() && file.canExecute()){
                return command + " is " + file.getAbsolutePath();
            }
        }
        return command + ": not found";
    }
}
