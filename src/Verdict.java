/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350386461
 */
public class Verdict{
    private String caseTitle;
    private String studentVerdict;
    private String reason;
    public Verdict(){
        this.caseTitle="none";
        this.studentVerdict="none";
        this.reason="none";
    }
    public Verdict(String caseTitle,String verdict,String reason){
        this.caseTitle=caseTitle;
        this.studentVerdict=verdict;
        this.reason=reason;
    }
    public void setCaseTitle(String title){
        this.caseTitle=title;
    }
    public String getCaseTitle(){
        return caseTitle;
    }
     public void setreason(String reason){
        this.reason=reason;
    }
    public String getreason(){
        return reason;
    }
     public void setstudentVerdict(String verdict){
        this.studentVerdict=verdict;
    }
    public String getstudentVerdict(){
        return studentVerdict;
    }
    public String toString(){
        return caseTitle+studentVerdict+reason;
    }
}
