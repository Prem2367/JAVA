class PasswordChecker{
    public boolean hasLength(String pw){
        return pw.length()>=8;
    }

    public boolean hasUppercase(String pw){
        return pw.matches(".*[A-Z].*");
    }

    public boolean hasDigit(String pw){
        return pw.matches(".*[0-9].*");
    }

    public boolean hasSpecialCharacter(String pw){
        return pw.matches(".*[^a-zA-Z0-9].*");
    }

    public String strength(String pw){
        int count=0;

        if(hasLength(pw)){
            count++;
        }

        if(hasUppercase(pw)){
            count++;
        }

        if(hasDigit(pw)){
            count++;
        }

        if(hasSpecialCharacter(pw)){
            count++;
        }

        if(count<=1){
            return "Weak";
        }
        else if(count<=3){
            return "Medium";
        }
        else{
            return "Strong";
        }
    }
}

public class D26DCE160_pr4{
    public static void main(String[] args){
        PasswordChecker checker=new PasswordChecker();

        String[] passwords={
            "abc",
            "password123",
            "Abcd1234",
            "Hello012"
        };

        for(String pw:passwords){
            System.out.println("\nPassword: "+pw);
            System.out.println("Length>=8: "+checker.hasLength(pw));
            System.out.println("Contains Uppercase: "+checker.hasUppercase(pw));
            System.out.println("Contains Digit: "+checker.hasDigit(pw));
            System.out.println("Contains Special Character: "+checker.hasSpecialCharacter(pw));
            System.out.println("Strength: "+checker.strength(pw));
        }
    }
}