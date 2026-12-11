(function(root){
  'use strict';
  const experimentalDoubleTap=[2,3,6,7,8,11];
  const doubleTap=[0,1,5,4,9,...experimentalDoubleTap];
  const options=[[0,1,2,3],doubleTap,[0,6,7,11],[0,6,8],[0,1,2,3],doubleTap,[0,6,7,11],[0,6,8]];
  const integer=(n,a,b)=>Number.isInteger(n)&&n>=a&&n<=b;
  const validBands=bands=>Array.isArray(bands)&&bands.length<=84&&bands.every(b=>b&&integer(b.fc,1,65535)&&integer(b.gain,-6,6));
  const editableEqDraft=bands=>validBands(bands)&&bands.length>0;
  function validateProfile(p){
    if(!p||typeof p.name!=='string'||!p.name.trim()||p.name.length>40)throw Error('方案名称无效');
    if(!p.settings||typeof p.settings!=='object'||Array.isArray(p.settings))throw Error('方案设置无效');
    const s=p.settings, checks={eq:[0,7],noise:[0,194],game:[0,1],spatial:[0,1],dual:[0,1],highQuality:[0,1],language:[0,2],promptVolume:[1,15]};
    for(const k of Object.keys(s)){
      if(k==='gestures'){
        if(!Array.isArray(s[k])||s[k].length!==8||s[k].some((v,i)=>!options[i].includes(v)))throw Error('方案包含未定义的手势动作');
      }else if(checks[k]){
        if(!integer(s[k],checks[k][0],checks[k][1]))throw Error('方案参数超出范围：'+k);
        if(k==='noise'&&![0,1,2,160,161,162,176,177,178,192,193,194].includes(s[k]))throw Error('方案包含未确认的降噪值');
      }else throw Error('方案包含不支持的参数：'+k);
    }
    if(s.highQuality===1&&(s.game===1||s.dual===1))throw Error('高音质解码与游戏/双连方案冲突');
    if(p.eqDraft!==undefined){
      if(!validBands(p.eqDraft))throw Error('EQ 草稿无效');
    }
    return p;
  }
  function fromState(name,state,eqDraft){
    const settings={};
    for(const k of ['eq','noise','game','spatial','dual','highQuality','language','promptVolume','gestures']){
      if(state[k]!==undefined&&state[k]!==null)settings[k]=state[k];
    }
    // Unknown/custom EQ mode is not silently converted into a stock preset.
    if(settings.eq===160)delete settings.eq;
    if(state.knownFirmware030&&settings.dual===255)delete settings.dual;
    return validateProfile({name:name.trim(),settings:settings,eqDraft:eqDraft,createdAt:Date.now()});
  }
  function plan(p,actual){
    validateProfile(p);
    const actions=[];
    const order=actual.knownFirmware030
      ?['highQuality','dual','game','spatial','eq','noise','language','promptVolume','gestures']
      :['highQuality','dual','game','eq','noise','spatial','language','promptVolume','gestures'];
    const keys=order.filter(k=>Object.prototype.hasOwnProperty.call(p.settings,k));
    if(!actual.knownFirmware030&&p.settings.highQuality===1){keys.splice(keys.indexOf('highQuality'),1);keys.push('highQuality');}
    const changesHighQuality=actual.knownFirmware030&&keys.includes('highQuality')&&p.settings.highQuality!==actual.highQuality;
    const changesSpatial=actual.knownFirmware030&&keys.includes('spatial')&&p.settings.spatial!==actual.spatial;
    for(const k of keys){
      const value=p.settings[k];
      const mayReset=(changesHighQuality&&['dual','game','noise'].includes(k))||(changesSpatial&&k==='eq');
      if(!mayReset&&JSON.stringify(value)===JSON.stringify(actual[k]))continue;
      if(k==='gestures')actions.push({action:'gestures',args:{values:value},field:k,value:value});
      else if(['highQuality','dual','game','spatial'].includes(k))actions.push({action:k,args:{on:value===1},field:k,value:value});
      else actions.push({action:k==='noise'?'ancDepth':k==='promptVolume'?'volume':k,args:{value:value},field:k,value:value});
    }
    return actions;
  }
  const api={options:options,experimentalDoubleTap,validateProfile:validateProfile,fromState:fromState,plan:plan,editableEqDraft};
  if(typeof module!=='undefined')module.exports=api;else root.T6sModel=api;
})(typeof window!=='undefined'?window:globalThis);
