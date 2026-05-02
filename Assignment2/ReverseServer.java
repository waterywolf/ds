import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

import ReverseModule.Reverse;
import ReverseModule.ReverseHelper;

class ReverseServer {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            // Get reference to RootPOA and activate POA manager
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            // Create servant
            ReverseImpl reverseImpl = new ReverseImpl();

            // Get object reference from servant
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(reverseImpl);
            Reverse href = ReverseHelper.narrow(ref);

            // Get naming context
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Bind object reference in naming
            String name = "Reverse";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Server ready and waiting...");

            // Wait for client requests
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
