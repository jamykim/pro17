package sec03.ex01;

import java.sql.Date;

public class NoticeVO {
	private String num;
	private String title;
	private Date postedDate;
	
	
	public NoticeVO()
	{
		System.out.println("NoticeVO 생성자호출");
		
	}
	
	public NoticeVO(String num, String title)
	{
		this.num = num;
		this.title= title;
		
	}
	
	public NoticeVO(String num, String title, Date postedDate )
	{
		this.num= num;
		this.title = title;
		this.postedDate = postedDate;
	}
	//각속성에대한 getter/setter
   public String getNum() {
	   return num;
   }
   
   public void setNum(String num) {
	   this.num = num;
   }
   public String getTitle() {
	   return title;
   }
   public void setTitle(String title) {
	   this.title = title;
   }
 
   public Date getPostedDate() {
	  return postedDate;
   }
   public void setPostedDate(Date postedDate) {
	   this.postedDate = postedDate;
   }
} 
