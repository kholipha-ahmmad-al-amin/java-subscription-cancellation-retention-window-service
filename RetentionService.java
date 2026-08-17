import java.time.*; import java.util.*;
public class RetentionService {
 static class Case { String id, customer, reason, status; Instant created; Case(String i,String c,String r){id=i;customer=c;reason=r;status="OPEN";created=Instant.now();} }
 private final Map<String,Case> cases=new LinkedHashMap<>();
 public boolean open(String id,String customer,String reason){ if(id==null||id.isBlank()||customer==null||customer.isBlank()||cases.containsKey(id)) return false; cases.put(id,new Case(id,customer,reason)); return true; }
 public boolean resolve(String id,String outcome){ Case c=cases.get(id); if(c==null||outcome==null||outcome.isBlank()||!c.status.equals("OPEN")) return false; c.status=outcome.toUpperCase(Locale.ROOT); return true; }
 public Case get(String id){return cases.get(id);}
 public static void main(String[] args)throws Exception{var s=new RetentionService(); s.open("r1","c1","price"); System.out.println(s.get("r1").status); }
}
