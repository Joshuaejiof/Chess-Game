/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import  java.awt.*;
import javax.swing.*;

public class chessBoard {
    JFrame frame;
   JPanel squares[][]=new JPanel[8][8];
   public chessBoard() {
       frame= new JFrame("Chess Board");
       frame.setSize(400,200);
       frame.setLayout(new GridLayout(8,8));
       for(int i=0;i<8;i++) {
           for(int j=0; j<8; j++) {
               squares[i][j]=new JPanel();
               if((i +j)%2==0 )          {
                   squares[i][j].setBackground(Color.black);
               } else {
                   squares[i][j].setBackground(Color.white);
               
               }
           frame.add(squares[i][j]);
          
   }
       }

    //---------------------------------------------------------------------------------------
    //---------------------------------------------------------------------------------------      
    //                                  White pieces
    //---------------------------------------------------------------------------------------
    //--------------------------------------------------------------------------------------- 
    
    
    //                                   white pawns  
    squares[1][0].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][1].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][2].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][3].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][4].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][5].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][6].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));
    squares[1][7].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\pawn.png")));

     //                                 white rooks
    squares[0][0].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteRook.png")));
    squares[0][7].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteRook.png")));

     //                                 white knight
   squares[0][1].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteKnight.png")));
   squares[0][6].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteKnight.png")));
   
   //                                   white bishop
  squares[0][2].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteBishop.png")));
  squares[0][5].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteBishop.png")));

  //                                   white king
  squares[0][3].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteKing.png")));

  //                                   white queen
   squares[0][4].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\whiteQueen.png")));

    //---------------------------------------------------------------------------------------
    //---------------------------------------------------------------------------------------
    //                              Black Pieces
    //---------------------------------------------------------------------------------------
    //---------------------------------------------------------------------------------------   
    //                                   black pawns
    squares[6][0].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][1].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][2].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][3].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][4].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][5].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][6].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));
    squares[6][7].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackPawn.png")));

    
   
    //                                   black rooks
    squares[7][0].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackRook.png")));
    squares[7][7].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackRook.png")));
  //                                    black knight
   squares[7][1].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackKnight.png")));
   squares[7][6].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackKnight.png")));
  
   //                                   black bishop
    squares[7][2].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackBishop.png")));
   squares[7][5].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackBishop.png")));
   //                                   black king
    squares[7][3].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackKing.png")));
  
  
  //                                   black queen
   squares[7][4].add(new JLabel(new ImageIcon("C:\\Users\\nathanael\\Pictures\\Screenshots\\blackQueen.png")));
   
   
   frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   frame.pack();
    frame.setVisible(true);
   }


    
}