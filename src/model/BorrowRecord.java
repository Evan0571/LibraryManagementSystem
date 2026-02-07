package model;

import java.sql.Date;

public class BorrowRecord {
    private int id;
    private int bookId;
    private String userName;
    private Date borrowDate;
    private Date returnDate;

    public int getId() { 
    	return id; 
    }
    public void setId(int id) {
    	this.id = id; 
    }
    
    public int getBookId() { 
    	return bookId; 
    }
    public void setBookId(int bookId) { 
    	this.bookId = bookId; 
    }
    
    public String getUserName() { 
    	return userName; 
    }
    public void setUserName(String userName) { 
    	this.userName = userName; 
    }
    
    public Date getBorrowDate() { 
    	return borrowDate; 
    }
    public void setBorrowDate(Date borrowDate) { 
    	this.borrowDate = borrowDate; 
    }
    
    public Date getReturnDate() { 
    	return returnDate; 
    }
    public void setReturnDate(Date returnDate) { 
    	this.returnDate = returnDate; 
    }
}
