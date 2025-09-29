
/**
 * class establishing a profile and related data.
 *
 * @author Carlos Mercedes
 * @version 20250213
 */
public class profile
{
    // instance variables - profile data
    private String name;
    private int age;
    private String userName;
    private String passWord;
    private int currentFriends;
    private int allFriends;
    
    //Instance var initialized
    /**
     * Initializes all instance variables in empty form.
     */
    public profile()
    {
    name = "";
    age = 0;
    userName = "";
    passWord = "";
    currentFriends = 0;
    allFriends = 0;
    }
    /**
     * Initializes all instance variables (name, age, userName, passWord, currentFriends, allFriends) to corresponding param variable.
     * 
     * @param n Name
     * @param un userName
     * @param pw passWord
     */
    public profile(String n, int a, String un, String pw, int cf, int af)
    {
    name = n;
    age = a;
    userName = un;
    passWord = pw;
    currentFriends = cf;
    allFriends = af;
    }
    
    //Returns var
    /**
     * Returns name attached to profile
     * 
     * 
     * @return    the name attached to the profile
     */
    public String getName()
    { 
        return name;
    }
    
    /**
     * Returns age attached to profile
     * 
     * 
     * @return    the age attached to the profile
     */
    public int getAge()
    { 
        return age;
    }
    
    /**
     * Returns username attached to profile
     * 
     * 
     * @return    the username attached to the profile
     */
    public String getUserName()
    { 
        return userName;
    }
    
    /**
     * Returns password attached to profile
     * 
     * 
     * @return    the password attached to the profile
     */
    public String getPassWord()
    { 
        return passWord;
    }
    
    /**
     * Returns number of current friends attached to profile
     * 
     * 
     * @return    the number of current friends attached to the profile
     */
    public int getCurrentFriends()
    { 
        return currentFriends;
    }
    
    /**
     * Returns all friends attached to profile
     * 
     * 
     * @return    all friends attached to the profile
     */
    public int getAllFriends()
    { 
        return allFriends;
    }
    
    //Change name, age, username, password var
    /**
     * Sets name attached to profile
     * 
     * 
     * @param n  the name attached to the profile
     */
    public void setName(String n)
    { 
        name = n;
    }
    
    /**
     * Set age attached to profile
     * 
     * 
     * @param a the age attached to the profile
     */
    public void setAge(int a)
    { 
        age = a;
    }
    
    /**
     * Set username attached to profile
     * 
     * 
     * @param un the username attached to the profile
     */
    public void setUserName(String un)
    { 
        userName = un;
    }
    
    /**
     * Set password attached to profile
     * 
     * 
     * @param pw the password attached to the profile
     */
    public void setPassword(String pw)
    { 
        passWord = pw;
    }
    
    //Changing number of friends on profile, and returning friend count
    /**
     * Adds friend(s) to current friends and all friends
     * 
     * 
     * 
     */
    public void addFriend()
    { 
        currentFriends = currentFriends + 1;
        allFriends = allFriends + 1;
    }
    
    /**
     * Removes friend(s) from current friends
     * 
     * 
     * @param  end  the friend(s) being removed
     */
    public void subtractEnd()
    { 
        currentFriends = currentFriends - 1;
    }
    
         /**
     * Returns the total number of friends deleted
     * 
     * 
     * @return number of friends deleted
     */
    public int getEnded()
    { 
        return allFriends - currentFriends;
    }
}
