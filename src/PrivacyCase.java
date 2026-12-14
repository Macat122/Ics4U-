/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350386461
 */
public class PrivacyCase extends EthicsCase{
    private String dataType;
    public PrivacyCase(String caseTitle, String description,String dataType){
        super(caseTitle, description,"PrivacyCase");
        this.dataType=dataType;
    }
    public String getdataType(){
        return dataType;
    }
    public String toString (){
        return super.toString()+dataType;
    }
}
