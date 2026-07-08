class youtube {
    void youtubeDetail(){
        System.out.println("coding channel"); 
    }
}
class cooking extends youtube{

    void cookingDetail(){
        System.out.println("cooking channel");
    ]
}
class news extends youtube(){
    void newsDetail(){
        System.out.println("news");
    
    }
}
public class hierachical{
    public static void main(String[]args){
        news obj=new news();
        obj.youtubeDetail();
        obj.cookingDetail();

        news s=new news();
        s.newsDetail();
    }
}

  