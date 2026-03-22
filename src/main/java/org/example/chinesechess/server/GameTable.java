package org.example.chinesechess.server;

import org.example.chinesechess.common.board.ChessBoardInitializer;

public class GameTable {

	
	private int [][] GameData=new int[9][10];
	private SocketGame [] socketgames=new SocketGame[2];
	private String seatFlag="00";  //???????????????? 00????????10??01??11
	
	//????????????????
	public String getTableFalgs(){
		return seatFlag;
	}
	
	//?????????????????????§Ö?Socket????
	public SocketGame getSocketGameByIndex(int index){
		return socketgames[index];
	}
	
	//?????????§Ø????Socket????
	public SocketGame getAnotherSocketGame(SocketGame curr){
		for (int i = 0; i < socketgames.length; i++) {
			SocketGame socket=socketgames[i];
			if(socket!=curr)
				return socket;
		}
		return null;
	}
	
	public void setTableFlags(int side,char flag){
		//side???flag0?????????1????
		if(side==0){
			seatFlag=flag+""+seatFlag.charAt(side+1);
        }
        else{
            seatFlag=seatFlag.charAt(side-1)+""+flag;
        }
    }
	
	//???¡À??
	public void setSide(int side, SocketGame sg){
		//side:0??1
		socketgames[side]=sg;
		setTableFlags(side,'1');
    }
	public void cancelSide(int side){
		//side:0??1
		socketgames[side]=null;
		setTableFlags(side,'0');
    }
	
	//???????
    public void resetData(){
		ChessBoardInitializer.resetToInitialPosition(GameData);
	}
    public int [][]getGameData(){
    	return GameData;
    }
    
    public void setGameData(int i,int j,int posValue){
    	GameData[i][j]=posValue;
	}
}
