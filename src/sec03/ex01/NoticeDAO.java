package sec03.ex01;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class NoticeDAO {

	private DataSource dataFactory;
	private Connection conn;
	private PreparedStatement pstmt;
	
	public NoticeDAO()
	{
		try
		{
	    	Context ctx = new InitialContext();
	    	Context envContext = (Context) ctx.lookup("java:/comp/env");
	 		dataFactory = (DataSource)envContext.lookup("jdbc/oracle");
				
	    } catch (Exception e)
	    {
		e.printStackTrace();
	    }
    }
	
	public List<NoticeVO> listNotice()
	{ 
		List<NoticeVO> noticesList = new ArrayList<NoticeVO>();
		try
		{
			conn = dataFactory.getConnection();
			String query = "select * from t_notice order by postedDate";
			System.out.println(query);
			pstmt = conn.prepareStatement(query);
			ResultSet rs = pstmt.executeQuery();
			while (rs.next())
			{
		      String num = rs.getString("num");
		      String title = rs.getString("title");
		      Date postedDate = rs.getDate("postedDate");
		      NoticeVO noticeVO = new NoticeVO(num, title, postedDate);
		      noticesList.add(noticeVO);
			}
			
			rs.close();
			pstmt.close();
			conn.close();
		} catch (SQLException e)
		{ 
			e.printStackTrace();
		}
		 return noticesList;
 	}
		public void addNotice(NoticeVO m)
		{ 
			try
			{ 
			conn= dataFactory.getConnection();
			String num = m.getNum();
			String title =m.getTitle();
			String query = "INSERT INTO t_notice(num, title)" + " VALUES(?, ?)";
			System.out.println(query);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, num);
			pstmt.setString(2, title);
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
			
			}catch (SQLException e)
			{
				e.printStackTrace();
			
		}      
		       
	}
}
