/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mediaalunos;
import java.util.Scanner;

/**
*
* @author Vitor Auricchio
* Entrada: 3 notas
* Saída: média das notas e o conceito
*/
public class MediaAlunos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float nota1, nota12, nota13, nota2, nota22, nota23, nota3, nota32, nota33;
        float media1, media2, media3 = 0;
        
        System.out.println("Digite o nome do primeiro aluno:");
        String aluno1 = input.nextLine();
        
        System.out.println("Digite o nome do segundo aluno:");
        String aluno2 = input.nextLine();
        
        System.out.println("Digite o nome do terceiro aluno:");
        String aluno3 = input.nextLine();
        
            // recebe a nota do primeiro aluno
            System.out.println("Digite a primeira nota de "+aluno1+":");
            nota1 = input.nextFloat(); // nota13 = 1°aluno, 1°nota
            System.out.println("Digite a segunda nota de "+aluno1+":");
            nota12 = input.nextFloat(); // nota12 = 1°aluno, 2°nota
            System.out.println("Digite a terceira nota de "+aluno1+":");
            nota13 = input.nextFloat(); // nota13 = 1°aluno, 3°nota
            
            media1=(nota1+nota12+nota13)/3;
            if ((media1>=0)&&(media1<5)){
        System.out.println("Seu conceito é D");
    }
            if ((media1>=5)&&(media1<8)){
        System.out.println("Seu conceito é C");
    }
            if ((media1>=8)&&(media1<9)){
        System.out.println("Seu conceito é B");
    }
            if ((media1>=9)&&(media1<=10)){
        System.out.println("Seu conceito é A");
    }
            System.out.println("A média de "+aluno1+" é "+media1);
            
            // recebe a nota do segundo aluno
            System.out.println("Digite a primeira nota de "+aluno2+":");
            nota2 = input.nextFloat(); // nota2 = 2°aluno, 1°nota
            System.out.println("Digite a segunda nota de "+aluno2+":");
            nota22 = input.nextFloat(); // nota22 = 2°aluno, 2°nota
            System.out.println("Digite a terceira nota de "+aluno2+":");
            nota23 = input.nextFloat(); // nota23 = 2°aluno, 3°nota
            
            media2=(nota2+nota22+nota23)/3;
            if ((media2>=0)&&(media2<5)){
        System.out.println("Seu conceito é D");
    }
            if ((media2>=5)&&(media2<8)){
        System.out.println("Seu conceito é C");
    }
            if ((media2>=8)&&(media2<9)){
        System.out.println("Seu conceito é B");
    }
            if ((media2>=9)&&(media2<=10)){
        System.out.println("Seu conceito é A");
    }  
            System.out.println("A média de "+aluno2+" é "+media2);
            
            // recebe a nota do terceiro aluno
            System.out.println("Digite a primeira nota de "+aluno3+":");
            nota3 = input.nextFloat(); // nota3 = 3aluno, 1°nota
            System.out.println("Digite a segunda nota de "+aluno3+":");
            nota32 = input.nextFloat(); //nota32 = 3°aluno, 2°nota
            System.out.println("Digite a terceira nota de "+aluno3+":");
            nota33 = input.nextFloat(); // nota33 = 3°aluno, 3°nota

            media3=(nota3+nota32+nota33)/3;
            if ((media3>=0)&&(media3<5)){
        System.out.println("Seu conceito é D");
    }
            if ((media3>=5)&&(media3<8)){
        System.out.println("Seu conceito é C");
    }
            if ((media3>=8)&&(media3<9)){
        System.out.println("Seu conceito é B");
    }
            if ((media3>=9)&&(media3<=10)){
        System.out.println("Seu conceito é A");
    }  
            System.out.println("A média de "+aluno3+" é "+media3);
            
           input.close();
            }  
        }
    

