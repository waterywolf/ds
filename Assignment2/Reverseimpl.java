import ReverseModule.ReversePOA;

class ReverseImpl extends ReversePOA {

    ReverseImpl() {
        super();
        System.out.println("Reverse Object Created");
    }

    public String reverse_string(String str) {
        StringBuffer sb = new StringBuffer(str);
        sb.reverse();
        return sb.toString();   // FIXED: no extra text
    }
}
