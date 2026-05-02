import ReverseModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;
import java.io.*;

class ReverseClient {
    public static void main(String args[]) {
        try {
            // Initialize ORB
            ORB orb = ORB.init(args, null);

            // Get naming context
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Resolve the object reference
            String name = "Reverse";
            Reverse reverseRef = ReverseHelper.narrow(ncRef.resolve_str(name));

            // Take input
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter String: ");
            String input = br.readLine();

            // Call remote method
            String result = reverseRef.reverse_string(input);

            // Display output
            System.out.println("Output: " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
