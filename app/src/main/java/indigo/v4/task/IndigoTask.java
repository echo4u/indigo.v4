package indigo.v4.task;

import indigo.v4.dto.IndigoPack;
import v3.venus.mod.UriMethod;
import v3.venus.mod._uri;

public class IndigoTask {
    
	/**
	 * 매출 마감 월 리스트 : calling
	 * @param pack
	 * @return
	 * @throws Exception
	 */
    @_uri(method=UriMethod.GET, uri="bof/test")
    public void test(IndigoPack pack) throws Exception {


    }


	// /**
	//  * 매출 마감 월 리스트 : calling
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/month/req")
    // public LedgerPack sch_ledger_month_list_req(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_month_req", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }




	// /**
	//  * 매출 미마감 리스트 : calling
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/notyet")
    // public LedgerPack sch_ledger_list_res(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_notyet", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }

	// /**
	//  * 매출마감 : calling 
	//  * 
	//  * @param pack
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.PUT, uri="ledger/charge")
    // public void upd_report_order(LedgerPack pack) throws Exception {

	// 	Connection con = null;
	// 	try {
	// 		con = CatTower._connection();
	// 		con.setAutoCommit(false);
	// 		XeryDAO dao = CatTower._dao(con, pack.logTrace_());

	// 		for(LedgerPack p: pack.datas) {
	// 			p.USR_ID = pack.USR_ID;
	// 			p.USR_NM = pack.USR_NM;
	// 			GridSet ds = p.gridSet_();
	// 			if(4!= dao.queryRun("report.sch_report_stat", ds).getInt("stat")) {
	// 				throw new InternalException(new ErrPack(GreenCode.not_stat_charge));
	// 			}
	// 			//25.12.02 수정 : 매출 마감시 GRN_MAT_REPORT 테이블의 납품단가(unit_price), 납품금액(total_price)도 수정
	// 			// GRN_MAT_LEDGER 조정금액(adjust_amt) 은 청구금액(charge_amt) 으로 업데이트 
	// 			dao.queryRun("report.upd_report_ledger_res", ds);
	// 			dao.queryRun("ledger.ins_ledger",ds);
	// 			dao.queryRun("ledger.ins_ledger_h",ds);

	// 			// HashMap<String,Object> usrInfo = new HashMap<String,Object>();
	// 			// usrInfo.put("rpt_dtime", p.rpt_dtime);
	// 			// usrInfo.put("inven_sq", p.inven_seq);
	// 			// AdvBus.advertize("green/report/order", new ObjectMapper().writeValueAsBytes(usrInfo));

	// 		}

	// 		con.commit();

	// 	}catch(Exception e) {
	// 		if(null!=con){con.rollback();}
	// 		throw e;
	// 	}finally {
	// 		if(null!=con){
	// 			try{con.setAutoCommit(true);}catch(Exception e){}
	// 			try{con.close();}catch(Exception e){}
	// 		}
	// 	}

    // }

	// /**
	//  * 매입마감 : called 
	//  * 
	//  * @param pack
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.PUT, uri="ledger/charge/req")
    // public void upd_report_order_req(LedgerPack pack) throws Exception {

	// 	Connection con = null;
	// 	try {
	// 		con = CatTower._connection();
	// 		con.setAutoCommit(false);
	// 		XeryDAO dao = CatTower._dao(con, pack.logTrace_());

	// 		for(LedgerPack p: pack.datas) {
	// 			p.USR_ID = pack.USR_ID;
	// 			p.USR_NM = pack.USR_NM;
	// 			GridSet ds = p.gridSet_();
	// 			// if(4!= dao.queryRun("report.sch_report_stat", ds).getInt("stat")) {
	// 			// 	throw new InternalException(new ErrPack(GreenCode.not_stat_charge));
	// 			// }
	// 			dao.queryRun("ledger.ins_ledger_req",ds);
	// 			dao.queryRun("ledger.ins_ledger_h_req",ds);

	// 			// HashMap<String,Object> usrInfo = new HashMap<String,Object>();
	// 			// usrInfo.put("rpt_dtime", p.rpt_dtime);
	// 			// usrInfo.put("inven_sq", p.inven_seq);
	// 			// AdvBus.advertize("green/report/order", new ObjectMapper().writeValueAsBytes(usrInfo));

	// 		}

	// 		con.commit();

	// 	}catch(Exception e) {
	// 		if(null!=con){con.rollback();}
	// 		throw e;
	// 	}finally {
	// 		if(null!=con){
	// 			try{con.setAutoCommit(true);}catch(Exception e){}
	// 			try{con.close();}catch(Exception e){}
	// 		}
	// 	}

    // }

	// /**
	//  * 매출 마감진행 리스트 : calling
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/adjust")
    // public LedgerPack sch_ledger_list_adjust_res(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_adjust", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }

	// /**
	//  * 매출 마감진행 리스트 : called
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/adjust/req")
    // public LedgerPack sch_ledger_list_adjust_req(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_req", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }




	// /**
	//  * 매출 마감완료 리스트 : calling
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/finish")
    // public LedgerPack sch_ledger_list_finish_res(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_finish", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }

	// /**
	//  * 매입 마감완료 리스트 : called
	//  * @param pack
	//  * @return
	//  * @throws Exception
	//  */
    // @_uri(method=UriMethod.GET, uri="ledger/list/finish/req")
    // public LedgerPack sch_ledger_list_finish_req(LedgerPack pack) throws Exception {


	// 	try(Connection con = CatTower._connection()) {
	// 		Result rs  = CatTower._dao(con, pack.logTrace_()).queryRun("ledger.sch_ledger_finish_req", pack.gridSet_());

	// 		pack.datas = new ArrayList<LedgerPack>();
	// 		for(int index=0;index<rs.RESULT_CNT;index++) {

	// 			LedgerPack item = new LedgerPack();
	// 			pack.datas.add(item);
	// 			item._result(rs,index);
	// 		}

	// 	}

	// 	return pack;
    // }

}
