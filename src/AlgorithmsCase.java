/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350386461
 */
public class AlgorithmsCase extends EthicsCase{
    private String biasType;
    
    public AlgorithmsCase(String caseTitle, String description,String biasType){
        super(caseTitle,  description, "AlgorithmsCase");
        this.biasType=biasType;
    }
    public String getbiasType(){
        return biasType;
    }
    public String toString (){
        return super.toString()+biasType;
    }
}
